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

// [START vectorsearch_v1_dataobjectservice_dataobject_update]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Use the updateDataObject method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} collectionId - The caller-chosen ID of the Collection containing the DataObject.
 * @param {string} dataObjectId - The caller-chosen ID of the DataObject to update.
 */
async function updateDataObject(projectId, locationId, collectionId, dataObjectId) {
  try {
    const dataObject = {
      name: `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataObjects/${dataObjectId}`,
      data: {
        fields: {
          title: {
            stringValue: 'Updated Document Title',
          },
        },
      },
    };
    const updateMask = {
      paths: ['data'],
    };

    const request = {
      dataObject,
      updateMask,
    };

    const [response] = await client.updateDataObject(request);
    console.log(`Updated data object: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the collection and data object exist and that the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateDataObject failed for data object ${dataObjectId} in collection ${collectionId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1_dataobjectservice_dataobject_update]

module.exports = { updateDataObject };