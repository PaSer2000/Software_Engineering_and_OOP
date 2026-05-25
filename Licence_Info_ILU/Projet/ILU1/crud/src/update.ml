let mettre_a_jour_entree nom_fichier index nouvelles_donnees =
  let entrees = lire_entrees nom_fichier in
  let entrees_mises_a_jour = List.mapi (fun i entree -> if i = index then nouvelles_donnees else entree) entrees in
    let oc = open_out nom_fichier in
    output_string oc (String.concat "\n" entrees_mises_a_jour);
    close_out oc
