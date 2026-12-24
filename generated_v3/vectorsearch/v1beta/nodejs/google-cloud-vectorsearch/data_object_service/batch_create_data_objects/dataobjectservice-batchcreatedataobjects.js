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

// [START vectorsearch_v1beta_dataobjectservice_dataobjects_batchcreate]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Creates data objects in a batch within an existing Collection.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Collection is located (for example, 'us-central1').
 * @param {string} collectionId - The ID of an existing Collection.
 */
async function batchCreateDataObjects(projectId, locationId, collectionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;

    const vector1 = {
      dense: {
        values: [0.1, 0.2, 0.3, 0.4],
      },
    };
    const dataObject1 = {
      vectors: {
        'example-vector': vector1,
      },
    };
    const request1 = {
      parent,
      dataObjectId: 'example-data-object-1',
      dataObject: dataObject1,
    };

    const vector2 = {
      dense: {
        values: [0.5, 0.6, 0.7, 0.8],
      },
    };
    const dataObject2 = {
      vectors: {
        'example-vector': vector2,
      },
    };
    const request2 = {
      parent,
      dataObjectId: 'example-data-object-2',
      dataObject: dataObject2,
    };

    const requests = [request1, request2];

    const [response] = await client.batchCreateDataObjects({
      parent,
      requests,
    });

    console.log(
      `Created ${response.dataObjects ? response.dataObjects.length : 0} data objects.`
    );
    if (response.dataObjects) {
      for (const dataObject of response.dataObjects) {
        console.log(`Created data object: ${dataObject.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the collection exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the data object IDs are unique and do not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchCreateDataObjects request failed for collection ${collectionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1beta_dataobjectservice_dataobjects_batchcreate]

module.exports = {batchCreateDataObjects};