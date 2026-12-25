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

// [START vision_v1p4beta1_imageannotator_batch_annotate_images]

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Annotates images with feature detection using batchAnnotateImages.
 */
async function batchAnnotateImages() {
  try {
    // 1x1 transparent PNG byte buffer
    const image = {
      content: Buffer.from(
        'iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+A8AAQUBAScY42YAAAAASUVORK5CYII=',
        'base64'
      ),
    };

    const features = [
      {
        type: 'LABEL_DETECTION',
        maxResults: 5,
      },
    ];

    const requests = [
      {
        image,
        features,
      },
    ];

    const [response] = await client.batchAnnotateImages({requests});

    for (const imageResponse of response.responses) {
      if (imageResponse.error) {
        console.error(
          `Error: Image processing failed: ${imageResponse.error.message}`
        );
        continue;
      }

      console.log(
        `Labels detected: ${imageResponse.labelAnnotations ? imageResponse.labelAnnotations.length : 0}`
      );
      for (const label of imageResponse.labelAnnotations || []) {
        console.log(`- ${label.description} (confidence: ${label.score})`);
      }
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the image bytes and request parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchAnnotateImages request failed: ${err.message}`
      );
    }
  }
}

// [END vision_v1p4beta1_imageannotator_batch_annotate_images]

module.exports = { batchAnnotateImages };