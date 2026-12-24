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

// [START dataplex_v1_businessglossaryservice_glossarycategory_delete]

const {BusinessGlossaryServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new BusinessGlossaryServiceClient();

/**
 * Use the deleteGlossaryCategory method
 *
 * @param {string} locationId - The Google Cloud region where the glossary is located.
 * @param {string} glossaryId - The identifier of the parent Dataplex glossary.
 * @param {string} categoryId - The identifier of the Dataplex glossary category to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteGlossaryCategory(locationId, glossaryId, categoryId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}/categories/${categoryId}`;

    await client.deleteGlossaryCategory({name});
    console.log(`Deleted glossary category: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteGlossaryCategory request failed for category ${categoryId} in glossary ${glossaryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_businessglossaryservice_glossarycategory_delete]

module.exports = { deleteGlossaryCategory };