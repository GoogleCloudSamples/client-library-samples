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

// [START dataplex_v1_businessglossaryservice_glossaryterm_delete]

const {BusinessGlossaryServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new BusinessGlossaryServiceClient();

/**
 * Use the deleteGlossaryTerm method
 *
 * @param {string} locationId - The Google Cloud region where the glossary term is located.
 * @param {string} glossaryId - The ID of the parent glossary.
 * @param {string} termId - The ID of the glossary term to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteGlossaryTerm(locationId, glossaryId, termId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}/terms/${termId}`;

    await client.deleteGlossaryTerm({name});

    console.log(`Deleted glossary term: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the glossary term exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteGlossaryTerm request failed for term ${termId} in glossary ${glossaryId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_businessglossaryservice_glossaryterm_delete]

module.exports = { deleteGlossaryTerm };