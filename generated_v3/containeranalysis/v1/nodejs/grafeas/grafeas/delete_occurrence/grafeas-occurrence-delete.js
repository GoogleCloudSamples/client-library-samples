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

// [START containeranalysis_v1_grafeas_occurrence_delete]

const {GrafeasClient} = require('@google-cloud/grafeas');
const {status} = require('@grpc/grpc-js');

const client = new GrafeasClient();

/**
 * Use the deleteOccurrence method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} occurrenceId - The server-generated ID of the occurrence to delete.
 */
async function deleteOccurrence(projectId, occurrenceId) {
  try {
    const name = `projects/${projectId}/occurrences/${occurrenceId}`;

    await client.deleteOccurrence({name});
    console.log(`Occurrence deleted: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the occurrence exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteOccurrence failed for occurrence ${occurrenceId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END containeranalysis_v1_grafeas_occurrence_delete]

module.exports = { deleteOccurrence };