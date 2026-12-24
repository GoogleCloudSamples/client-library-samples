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

// [START vectorsearch_v1beta_dataobjectservice_dataobjects_batchupdate]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Updates data objects in a collection in batches.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the collection is located.
 * @param {string} collectionId - The ID of the Collection containing the DataObjects.
 * @param {string} dataObjectId - The ID of the DataObject to update.
 */
async function batchUpdateDataObjects(projectId, locationId, collectionId, dataObjectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const requests = [
      {
        dataObject: {
          name: `${parent}/dataObjects/${dataObjectId}`,
          data: {
            fields: {
              title: {stringValue: 'Updated Title'},
            },
          },
        },
        updateMask: {
          paths: ['data'],
        },
      },
    ];

    const [response] = await client.batchUpdateDataObjects({
      parent,
      requests,
    });

    console.log('Batch updated data objects successfully.');
    if (response && response.dataObjects) {
      for (const dataObject of response.dataObjects) {
        console.log(`Updated data object: ${dataObject.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchUpdateDataObjects request failed for data object ${dataObjectId} in collection ${collectionId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1beta_dataobjectservice_dataobjects_batchupdate]

module.exports = { batchUpdateDataObjects };