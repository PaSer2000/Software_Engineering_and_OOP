let supprimer_entree nom_fichier index =
  let entrees = lire_entrees nom_fichier in
  let entrees_mises_a_jour = List.filteri (fun i _ -> i <> index) entrees in
    let oc = open_out nom_fichier in
    output_string oc (String.concat "\n" entrees_mises_a_jour);
    close_out oc
