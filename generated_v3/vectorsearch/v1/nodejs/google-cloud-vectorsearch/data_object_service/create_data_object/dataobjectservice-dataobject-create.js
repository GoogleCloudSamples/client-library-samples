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

// [START vectorsearch_v1_dataobjectservice_dataobject_create]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Creates a DataObject in a Collection.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Collection is located.
 * @param {string} collectionId - The ID of the Collection to create the DataObject in.
 * @param {string} dataObjectId - The client-assigned ID of the DataObject to create.
 */
async function createDataObject(projectId, locationId, collectionId, dataObjectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const denseVector = {
      values: [0.1, 0.2, 0.3],
    };
    const dataObject = {
      data: {
        fields: {
          title: {
            stringValue: 'Sample document title',
          },
        },
      },
      vectors: {
        embedding: {
          dense: denseVector,
        },
      },
    };

    const request = {
      parent,
      dataObjectId,
      dataObject,
    };

    const [response] = await client.createDataObject(request);
    console.log(`Created data object: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the data object ID is unique and try again: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent collection exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: createDataObject failed for data object ${dataObjectId} in collection ${collectionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1_dataobjectservice_dataobject_create]

module.exports = { createDataObject };