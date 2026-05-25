let lire_entrees nom_fichier =
  let canal_entree = open_in nom_fichier in
  let rec lire_lignes acc =
    try
      let ligne = input_line canal_entree in
      lire_lignes (ligne :: acc)
    with End_of_file -> close_in canal_entree; List.rev acc
  in
  lire_lignes []