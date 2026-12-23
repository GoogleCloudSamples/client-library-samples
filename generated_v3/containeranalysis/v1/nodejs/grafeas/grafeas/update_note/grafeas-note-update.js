/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START containeranalysis_v1_grafeas_note_update]
'use strict';

const {GrafeasClient} = require('@google-cloud/grafeas');
const {status} = require('@grpc/grpc-js');

const client = new GrafeasClient({
  scopes: ['https://www.googleapis.com/auth/cloud-platform'],
});

/**
 * Updates an existing note using a field mask.
 *
 * @param {string} projectId - The Google Cloud project ID of the provider project hosting the note.
 * @param {string} noteId - The ID of the note to update (for example, 'example-note-id').
 */
async function updateNote(projectId, noteId) {
  try {
    const name = `projects/${projectId}/notes/${noteId}`;
    const note = {
      shortDescription: 'Updated short description',
    };
    const updateMask = {
      paths: ['short_description'],
    };

    const [updatedNote] = await client.updateNote({
      name,
      note,
      updateMask,
    });

    console.log(`Updated note: ${updatedNote.name}`);
    console.log(`Short description: ${updatedNote.shortDescription}`);
    return updatedNote;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Note not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateNote };
// [END containeranalysis_v1_grafeas_note_update]