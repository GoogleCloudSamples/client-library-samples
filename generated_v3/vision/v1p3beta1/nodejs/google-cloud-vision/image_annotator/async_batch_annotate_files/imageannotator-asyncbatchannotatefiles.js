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

// [START vision_v1p3beta1_imageannotator_async_batch_annotate_files]
'use strict';

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Annotates a PDF file asynchronously using a long-running operation.
 *
 * @param {string} bucketName Cloud Storage bucket name for output files.
 */
async function asyncBatchAnnotateFiles(bucketName) {
  const inputConfig = {
    mimeType: 'application/pdf',
    gcsSource: {uri: 'gs://cloud-samples-data/vision/pdf_tiff/census2010.pdf'},
  };

  const outputConfig = {
    gcsDestination: {uri: `gs://${bucketName}/vision-output/`},
  };

  const features = [{type: 'DOCUMENT_TEXT_DETECTION'}];

  const requests = [
    {
      inputConfig,
      features,
      outputConfig,
    },
  ];

  try {
    // Annotate files asynchronously using a long-running operation
    const [operation] = await client.asyncBatchAnnotateFiles({requests});
    const [response] = await operation.promise();

    console.log(`Operation completed: ${operation.name}`);
    if (response.responses) {
      console.log(`Processed ${response.responses.length} file(s).`);
    }
  } catch (err) {
    if (err.code !== undefined && Object.values(status).includes(err.code)) {
      console.error(
        `error: failed to annotate files for bucket ${bucketName}: (${err.code}) ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {asyncBatchAnnotateFiles};
// [END vision_v1p3beta1_imageannotator_async_batch_annotate_files]