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

// [START vision_v1p4beta1_imageannotator_async_batch_annotate_images]

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Use the asyncBatchAnnotateImages method
 *
 * @param {string} gcsInputUri - Google Cloud Storage URI of the input image to annotate (for example, 'gs://bucket-name/image.jpg').
 * @param {string} gcsOutputUri - Google Cloud Storage URI prefix where annotation results will be stored (for example, 'gs://bucket-name/output/').
 */
async function asyncBatchAnnotateImages(gcsInputUri, gcsOutputUri) {
  try {
    const outputConfig = {
      gcsDestination: {
        uri: gcsOutputUri,
      },
      batchSize: 20,
    };
    const requests = [
      {
        image: {
          source: {
            imageUri: gcsInputUri,
          },
        },
        features: [
          {
            type: 'LABEL_DETECTION',
            maxResults: 5,
          },
        ],
      },
    ];

    const [operation] = await client.asyncBatchAnnotateImages({
      requests,
      outputConfig,
    });

    const [filesResponse] = await operation.promise();
    console.log(
      `Batch annotation complete. Results saved to: ${outputConfig.gcsDestination.uri}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the input image exists and the Cloud Storage URI is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check permissions for the specified Cloud Storage URIs: ${err.message}`
      );
    } else {
      console.error(
        `Error: asyncBatchAnnotateImages request failed for input URI ${gcsInputUri}: ${err.message}`
      );
    }
  }
}

// [END vision_v1p4beta1_imageannotator_async_batch_annotate_images]

module.exports = { asyncBatchAnnotateImages };