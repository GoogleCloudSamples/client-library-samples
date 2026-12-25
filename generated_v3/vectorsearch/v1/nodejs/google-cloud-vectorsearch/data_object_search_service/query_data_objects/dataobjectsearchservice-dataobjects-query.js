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

// [START vectorsearch_v1_dataobjectsearchservice_query_data_objects]

const {DataObjectSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectSearchServiceClient();

/**
 * Use the queryDataObjects method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Collection is located.
 * @param {string} collectionId - The caller-chosen ID of the Collection.
 */
async function queryDataObjects(projectId, locationId, collectionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const request = {
      parent,
    };

    const [response] = await client.queryDataObjects(request);
    console.log(`Query completed successfully for collection: ${parent}`);
    for (const result of response.results || []) {
      console.log(`Data object: ${result.dataObject?.name || result.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: QueryDataObjects failed for collection ${collectionId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END vectorsearch_v1_dataobjectsearchservice_query_data_objects]

module.exports = { queryDataObjects };