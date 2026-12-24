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

// [START translate_v3_translationservice_import_data]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Imports data into a Translation dataset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service and dataset are located (for example, 'us-central1').
 * @param {string} datasetId - The server-generated ID of the dataset (for example, 'TRD123456789').
 */
async function importData(projectId, locationId, datasetId) {
  try {
    const dataset = `projects/${projectId}/locations/${locationId}/datasets/${datasetId}`;
    const inputConfig = {
      inputFiles: [
        {
          usage: 'UNASSIGNED',
          gcsSource: {
            inputUri: 'gs://cloud-samples-data/translation/en-es.tsv',
          },
        },
      ],
    };

    const request = {
      dataset,
      inputConfig,
    };

    // ImportData initiates a long-running operation
    const [operation] = await client.importData(request);
    console.log(`Waiting for operation ${operation.name} to complete...`);

    // Wait for data import to finish
    await operation.promise();
    console.log(`Data imported successfully into dataset: ${dataset}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Dataset not found (projectId=${projectId}, locationId=${locationId}, datasetId=${datasetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, datasetId=${datasetId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, locationId=${locationId}, datasetId=${datasetId}): ${err.message}`);
    } else {
      console.error(`error: Import data operation failed (projectId=${projectId}, locationId=${locationId}, datasetId=${datasetId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = {importData};
// [END translate_v3_translationservice_import_data]