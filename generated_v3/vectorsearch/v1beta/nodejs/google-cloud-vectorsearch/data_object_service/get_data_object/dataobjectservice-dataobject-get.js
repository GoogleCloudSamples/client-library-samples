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

// [START vectorsearch_v1beta_dataobjectservice_dataobject_get]

const {DataObjectServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectServiceClient();

/**
 * Use the getDataObject method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Collection and DataObject reside.
 * @param {string} collectionId - The ID of the Collection.
 * @param {string} dataObjectId - The ID of the DataObject to retrieve.
 */
async function getDataObject(projectId, locationId, collectionId, dataObjectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataObjects/${dataObjectId}`;

    const [response] = await client.getDataObject({name});

    console.log(`Retrieved data object: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetDataObject failed for data object ${dataObjectId} in collection ${collectionId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END vectorsearch_v1beta_dataobjectservice_dataobject_get]

module.exports = { getDataObject };