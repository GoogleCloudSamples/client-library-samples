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

'use strict';

// [START containeranalysis_v1_grafeas_notes_batchcreate]

const {GrafeasClient} = require('@google-cloud/grafeas');
const {status} = require('@grpc/grpc-js');

const client = new GrafeasClient();

/**
 * Creates notes in a batch.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} noteId - The ID of the note to create in the batch (for example, 'example-note-id'). Caller-chosen; must be unique within the project.
 */
async function batchCreateNotes(projectId, noteId) {
  try {
    const hint = {
      humanReadableName: 'example-authority',
    };
    const note = {
      shortDescription: 'Sample note for batch creation',
      attestation: {hint},
    };
    const notes = {
      [noteId]: note,
    };
    const parent = `projects/${projectId}`;

    const [response] = await client.batchCreateNotes({
      parent,
      notes,
    });

    console.log(`Created ${response.notes.length} note(s).`);
    for (const createdNote of response.notes) {
      console.log(`Note name: ${createdNote.name}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the note ID is unique: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchCreateNotes request failed for note ${noteId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END containeranalysis_v1_grafeas_notes_batchcreate]

module.exports = { batchCreateNotes };