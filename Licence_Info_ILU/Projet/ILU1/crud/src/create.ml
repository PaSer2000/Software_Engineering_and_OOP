let creer_entree nom_fichier donnees =
  let oc = open_out_gen [Open_wronly; Open_append; Open_creat] 0o666 nom_fichier in
  output_string oc (String.concat "," donnees ^ "\n");
  close_out oc