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

// [START vectorsearch_v1_vectorsearchservice_export_data_objects]

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient();

/**
 * Use the exportDataObjects method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Collection is located.
 * @param {string} collectionId - The ID of the Collection from which to export data objects.
 * @param {string} gcsOutputUri - The Cloud Storage URI prefix where data objects will be exported.
 */
async function exportDataObjects(projectId, locationId, collectionId, gcsOutputUri) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const gcsDestination = {
      exportUri: gcsOutputUri,
      format: 'JSONL',
    };

    const [operation] = await client.exportDataObjects({
      name,
      gcsDestination,
    });

    console.log(`Export operation started for collection: ${collectionId}`);
    const [response] = await operation.promise();
    console.log(`Export data objects completed: ${JSON.stringify(response)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the collection exists and the collection ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ExportDataObjects request failed for collection ${collectionId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END vectorsearch_v1_vectorsearchservice_export_data_objects]

module.exports = { exportDataObjects };