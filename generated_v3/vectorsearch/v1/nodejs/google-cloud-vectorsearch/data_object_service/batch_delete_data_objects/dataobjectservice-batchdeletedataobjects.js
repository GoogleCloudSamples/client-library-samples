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

// [START vectorsearch_v1_dataobjectservice_dataobjects_batchdelete]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Use the batchDeleteDataObjects method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} collectionId - ID of the Collection (for example, 'example-collection-id')
 * @param {string} dataObjectId - The ID of the data object to delete.
 */
async function batchDeleteDataObjects(projectId, locationId, collectionId, dataObjectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const requests = [
      {
        name: `${parent}/dataObjects/${dataObjectId}`,
      },
    ];

    await client.batchDeleteDataObjects({
      parent,
      requests,
    });

    console.log(`Successfully deleted data object: ${dataObjectId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchDeleteDataObjects request failed for data object ${dataObjectId} in collection ${collectionId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1_dataobjectservice_dataobjects_batchdelete]

module.exports = { batchDeleteDataObjects };