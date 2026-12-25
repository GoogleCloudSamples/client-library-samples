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

// [START vision_v1p2beta1_imageannotator_async_batch_annotate_files]
'use strict';

const {ImageAnnotatorClient} = require('@google-cloud/vision');

const client = new ImageAnnotatorClient();

/**
 * Performs asynchronous batch annotation on files stored in Cloud Storage.
 *
 * @param {string} gcsSourceUri Cloud Storage URI of the input PDF file.
 * @param {string} gcsDestinationUri Cloud Storage URI prefix for output JSON files.
 */
async function asyncBatchAnnotateFiles(
  gcsSourceUri = 'gs://example-bucket/example-document.pdf',
  gcsDestinationUri = 'gs://example-bucket/output/',
) {
  try {
    const inputConfig = {
      gcsSource: {uri: gcsSourceUri},
      mimeType: 'application/pdf',
    };
    const outputConfig = {
      gcsDestination: {uri: gcsDestinationUri},
      batchSize: 2,
    };
    const features = [{type: 'DOCUMENT_TEXT_DETECTION'}];

    const requests = [
      {
        inputConfig,
        features,
        outputConfig,
      },
    ];

    // Submit the long-running operation to annotate files
    const [operation] = await client.asyncBatchAnnotateFiles({requests});
    const [response] = await operation.promise();

    console.log('Batch file annotation operation completed.');
    for (const fileResponse of response.responses || []) {
      const destinationUri = fileResponse.outputConfig?.gcsDestination?.uri;
      console.log(`Results written to: ${destinationUri}`);
    }
  } catch (err) {
    if (typeof err.code === 'number') {
      console.error(
        `error: asyncBatchAnnotateFiles failed (gcsSourceUri=${gcsSourceUri}, gcsDestinationUri=${gcsDestinationUri}, code=${err.code}): ${err.message}`,
      );
    }
    throw err;
  }
}

module.exports = { asyncBatchAnnotateFiles };
// [END vision_v1p2beta1_imageannotator_async_batch_annotate_files]