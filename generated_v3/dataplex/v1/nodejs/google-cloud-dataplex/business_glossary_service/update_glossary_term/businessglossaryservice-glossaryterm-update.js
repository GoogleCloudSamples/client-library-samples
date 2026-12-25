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

// [START dataplex_v1_businessglossaryservice_glossaryterm_update]

const {BusinessGlossaryServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new BusinessGlossaryServiceClient();

/**
 * Use the updateGlossaryTerm method
 *
 * @param {string} locationId - The Google Cloud region of the glossary and term.
 * @param {string} glossaryId - The identifier of the parent Glossary.
 * @param {string} termId - The identifier of the GlossaryTerm to update.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function updateGlossaryTerm(locationId, glossaryId, termId, projectId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const term = {
      name: `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}/terms/${termId}`,
      description: 'Updated glossary term description',
    };

    const [response] = await client.updateGlossaryTerm({
      term,
      updateMask,
    });

    console.log(`Updated glossary term: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateGlossaryTerm request failed for term ${termId} in glossary ${glossaryId}, location ${locationId}, and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_businessglossaryservice_glossaryterm_update]

module.exports = { updateGlossaryTerm };