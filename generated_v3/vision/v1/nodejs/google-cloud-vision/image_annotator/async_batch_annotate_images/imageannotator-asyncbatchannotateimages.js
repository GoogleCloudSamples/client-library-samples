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

// [START vision_v1_imageannotator_async_batch_annotate_images]

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Use the asyncBatchAnnotateImages method
 *
 * @param {string} gcsInputUri - Google Cloud Storage URI of the input image to annotate.
 * @param {string} gcsOutputUri - Google Cloud Storage URI prefix where annotation result files will be stored.
 */
async function asyncBatchAnnotateImages(gcsInputUri, gcsOutputUri) {
  try {
    const imageSource = {imageUri: gcsInputUri};
    const features = [{type: 'LABEL_DETECTION', maxResults: 5}];
    const requests = [
      {
        image: {source: imageSource},
        features: features,
      },
    ];

    const gcsDestination = {uri: gcsOutputUri};
    const outputConfig = {
      gcsDestination: gcsDestination,
      batchSize: 1,
    };

    const [operation] = await client.asyncBatchAnnotateImages({
      requests,
      outputConfig,
    });

    console.log('Waiting for the batch annotation operation to complete...');
    await operation.promise();

    console.log(`Annotation results written to: ${gcsOutputUri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the specified Cloud Storage resources exist: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the Cloud Storage URIs and image formats are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: AsyncBatchAnnotateImages failed for input ${gcsInputUri} and output destination ${gcsOutputUri}: ${err.message}`
      );
    }
  }
}

// [END vision_v1_imageannotator_async_batch_annotate_images]

module.exports = { asyncBatchAnnotateImages };