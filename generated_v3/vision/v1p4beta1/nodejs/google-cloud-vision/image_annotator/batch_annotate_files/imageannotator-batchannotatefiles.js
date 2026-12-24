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

// [START vision_v1p4beta1_imageannotator_batch_annotate_files]

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Use the batchAnnotateFiles method
 *
 * @param {string} gcsInputUri - The Google Cloud Storage URI of the input file to annotate (for example, 'gs://bucket_name/object_name'). Supported formats are PDF, TIFF, and GIF.
 */
async function batchAnnotateFiles(gcsInputUri) {
  try {
    const inputConfig = {
      gcsSource: {uri: gcsInputUri},
      mimeType: 'application/pdf',
    };
    const features = [{type: 'DOCUMENT_TEXT_DETECTION'}];
    const requests = [
      {
        inputConfig,
        features,
      },
    ];

    const [response] = await client.batchAnnotateFiles({requests});

    for (const fileResponse of response.responses) {
      console.log(`Annotated file responses: ${fileResponse.responses ? fileResponse.responses.length : 0}`);
      if (fileResponse.responses) {
        for (const pageResponse of fileResponse.responses) {
          if (pageResponse.fullTextAnnotation) {
            console.log(`Detected text: ${pageResponse.fullTextAnnotation.text.trim()}`);
          }
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the input file exists and the URI is correct: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Error: Verify that the input file format and request parameters are valid: ${err.message}`);
    } else {
      console.error(`Error: BatchAnnotateFiles operation failed for file ${gcsInputUri}: ${err.message}`);
    }
  }
}

// [END vision_v1p4beta1_imageannotator_batch_annotate_files]

module.exports = { batchAnnotateFiles };