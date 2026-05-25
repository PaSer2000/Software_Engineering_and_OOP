let creer_entree nom_fichier donnees =
  let oc = open_out_gen [Open_wronly; Open_append; Open_creat] 0o666 nom_fichier in
  output_string oc (String.concat "," donnees ^ "\n");
  close_out oc

let lire_entrees nom_fichier =
  let canal_entree = open_in nom_fichier in
  let rec lire_lignes acc =
    try
      let ligne = input_line canal_entree in
      lire_lignes (ligne :: acc)
    with End_of_file -> close_in canal_entree; List.rev acc
  in
  lire_lignes []

let mettre_a_jour_entree nom_fichier index nouvelles_donnees =
  let entrees = lire_entrees nom_fichier in
  let entrees_mises_a_jour = List.mapi (fun i entree -> if i = index then nouvelles_donnees else entree) entrees in
    let oc = open_out nom_fichier in
    output_string oc (String.concat "\n" entrees_mises_a_jour);
    close_out oc

let supprimer_entree nom_fichier index =
  let entrees = lire_entrees nom_fichier in
  let entrees_mises_a_jour = List.filteri (fun i _ -> i <> index) entrees in
    let oc = open_out nom_fichier in
    output_string oc (String.concat "\n" entrees_mises_a_jour);
    close_out oc
