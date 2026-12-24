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

// [START dataplex_v1_businessglossaryservice_glossarycategory_update]

const {BusinessGlossaryServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new BusinessGlossaryServiceClient();

/**
 * Use the updateGlossaryCategory method
 *
 * @param {string} locationId - The Google Cloud region where the glossary is located (for example, 'us-central1').
 * @param {string} glossaryId - The ID of the parent glossary (for example, 'customer-glossary').
 * @param {string} categoryId - The ID of the glossary category to update (for example, 'orders-category').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function updateGlossaryCategory(locationId, glossaryId, categoryId, projectId) {
  try {
    const updateMask = {
      paths: ['display_name'],
    };
    const category = {
      name: `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}/categories/${categoryId}`,
      displayName: 'Updated Category Name',
    };

    const request = {
      category,
      updateMask,
    };

    const [response] = await client.updateGlossaryCategory(request);
    console.log(`Updated category: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateGlossaryCategory request failed for category ${categoryId} in glossary ${glossaryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_businessglossaryservice_glossarycategory_update]

module.exports = { updateGlossaryCategory };