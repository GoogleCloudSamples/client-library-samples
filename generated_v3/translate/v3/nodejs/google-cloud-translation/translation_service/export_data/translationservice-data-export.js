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

// [START translate_v3_translationservice_export_data]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Exports a translation dataset to a Google Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the dataset is located (for example, 'us-central1').
 * @param {string} datasetId - The ID of the dataset to export (for example, 'example-dataset-id').
 * @param {string} outputUriPrefix - Google Cloud Storage URI to output directory (for example, 'gs://example-bucket/output/').
 */
async function exportData(projectId, locationId, datasetId, outputUriPrefix) {
  try {
    const outputConfig = {
      gcsDestination: {
        outputUriPrefix,
      },
    };
    const dataset = `projects/${projectId}/locations/${locationId}/datasets/${datasetId}`;

    const request = {
      dataset,
      outputConfig,
    };

    const [operation] = await client.exportData(request);
    console.log(`Operation initiated: ${operation.name}`);

    const [response] = await operation.promise();
    console.log(`Exported dataset successfully: ${dataset}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Dataset not found (project=${projectId}, location=${locationId}, dataset=${datasetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, dataset=${datasetId}, output=${outputUriPrefix}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, dataset=${datasetId}, output=${outputUriPrefix}): ${err.message}`);
    } else {
      console.error(`error: Translation exportData failed (project=${projectId}, location=${locationId}, dataset=${datasetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportData };
// [END translate_v3_translationservice_export_data]