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

// [START vision_v1_imageannotator_batch_annotate_files]

const {ImageAnnotatorClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ImageAnnotatorClient();

/**
 * Use the batchAnnotateFiles method
 *
 * @param {string} gcsInputUri - A Google Cloud Storage URI identifying the input file to process, such as a PDF, TIFF, or GIF file.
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
        pages: [1],
      },
    ];

    const [response] = await client.batchAnnotateFiles({requests});

    for (const fileResponse of response.responses) {
      console.log(`Total pages: ${fileResponse.totalPages}`);
      for (const pageResponse of fileResponse.responses) {
        const text = pageResponse.fullTextAnnotation
          ? pageResponse.fullTextAnnotation.text
          : 'No text found';
        console.log(`Extracted text: ${text}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the file URI is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the input configuration and file format are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchAnnotateFiles request failed for file ${gcsInputUri}: ${err.message}`
      );
    }
  }
}

// [END vision_v1_imageannotator_batch_annotate_files]

module.exports = { batchAnnotateFiles };