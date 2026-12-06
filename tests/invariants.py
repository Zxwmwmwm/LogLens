from pathlib import Path
import json
s=Path('src/LogLens.java').read_text(); manifest=json.loads(Path('manifest.json').read_text())
assert '1.26.66' in manifest['minecraft_versions'] and '1.26.66.*' in manifest['minecraft_versions']
assert 'box.setChecked(selected.contains(e.id))' in s and 'entry=null;box.setChecked' in s
assert 'LogSelection.collect(entries,selected)' in s and 'LogSelection.collect(filtered,null)' in s
assert 'copySelected.setOnClickListener(new View.OnClickListener(){public void onClick(View v){copy(LogSelection.collect(entries,selected));}})' in s
assert 'card.addView(copySelected,copyParams)' in s and 'Copy & paste (' in s
assert 'clipboard.setPrimaryClip(clip)' in s and 'ClipDescription.EXTRA_IS_SENSITIVE' in s
assert 'selected.remove(entries.remove(0).id)' in s
assert 'src/LogSelection.java' in Path('build.sh').read_text()
print('UI selection, copy, privacy and manifest guards passed')
