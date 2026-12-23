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

// [START vision_v1_imageannotator_async_batch_annotate_files]
'use strict';

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Performs document text detection on files stored in Cloud Storage asynchronously.
 *
 * @param {string} bucketName - Cloud Storage bucket name for output results.
 */
async function asyncBatchAnnotateFiles(bucketName) {
  try {
    const inputConfig = {
      gcsSource: {uri: 'gs://cloud-samples-data/vision/pdf_tiff/census2010.pdf'},
      mimeType: 'application/pdf',
    };

    const outputConfig = {
      gcsDestination: {uri: `gs://${bucketName}/results/`},
    };

    const features = [{type: 'DOCUMENT_TEXT_DETECTION'}];

    const requests = [
      {
        inputConfig,
        features,
        outputConfig,
      },
    ];

    const [operation] = await client.asyncBatchAnnotateFiles({requests});
    console.log(`Waiting for operation ${operation.name} to complete...`);

    const [response] = await operation.promise();
    console.log('Batch annotation completed.');

    for (const fileResponse of response.responses) {
      console.log(
        `Results written to: ${fileResponse.outputConfig.gcsDestination.uri}`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for bucket ${bucketName}:`, err.message);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for bucket ${bucketName}:`, err.message);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for bucket ${bucketName}:`, err.message);
    } else if (err.code) {
      console.error(`error: API operation failed with status ${err.code} for bucket ${bucketName}:`, err.message);
    } else {
      console.error(`error: Unexpected error for bucket ${bucketName}:`, err);
    }
    throw err;
  }
}

module.exports = { asyncBatchAnnotateFiles };
// [END vision_v1_imageannotator_async_batch_annotate_files]