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

// [START vectorsearch_v1beta_dataobjectservice_dataobject_create]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Use the createDataObject method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} collectionId - The ID of the Collection to create the DataObject in.
 * @param {string} dataObjectId - The caller-chosen ID of the DataObject to create. Must be 1-63 characters long and match the regex '[a-z](?:[-a-z0-9]{0,61}[a-z0-9])?'.
 */
async function createDataObject(projectId, locationId, collectionId, dataObjectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const dataObject = {
      vectors: {
        default: {
          dense: {
            values: [0.1, 0.2, 0.3, 0.4],
          },
        },
      },
      data: {
        title: 'Example document',
        category: 'reference',
      },
    };

    const request = {
      parent,
      dataObjectId,
      dataObject,
    };

    const [response] = await client.createDataObject(request);
    console.log(`Created DataObject: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the dataObjectId is unique and choose an unused identifier: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: createDataObject failed for dataObject ${dataObjectId} in collection ${collectionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1beta_dataobjectservice_dataobject_create]

module.exports = { createDataObject };