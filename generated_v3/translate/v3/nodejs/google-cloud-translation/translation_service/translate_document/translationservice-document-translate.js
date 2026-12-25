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

// [START translate_v3_translationservice_translate_document]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Generates a valid minimal PDF buffer with text for document translation.
 *
 * @returns {Buffer} A valid PDF document as a byte buffer.
 */
function createSamplePdfBuffer() {
  const streamContent = 'BT\n/F1 24 Tf\n100 700 Td\n(Hello world) Tj\nET\n';
  const header = '%PDF-1.4\n';
  const objects = [
    '1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n',
    '2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n',
    '3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n',
    '4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n',
    `5 0 obj\n<< /Length ${streamContent.length} >>\nstream\n${streamContent}endstream\nendobj\n`,
  ];

  let offset = header.length;
  const offsets = [0];
  for (const obj of objects) {
    offsets.push(offset);
    offset += obj.length;
  }

  let xref = `xref\n0 ${objects.length + 1}\n0000000000 65535 f \n`;
  for (let i = 1; i <= objects.length; i++) {
    xref += `${String(offsets[i]).padStart(10, '0')} 00000 n \n`;
  }

  const trailer = `trailer\n<< /Size ${objects.length + 1} /Root 1 0 R >>\nstartxref\n${offset}\n%%EOF\n`;

  return Buffer.from(header + objects.join('') + xref + trailer);
}

/**
 * Translates a document from one language to another.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 */
async function translateDocument(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const documentInputConfig = {
      content: createSamplePdfBuffer(),
      mimeType: 'application/pdf',
    };
    const targetLanguageCode = 'es';

    const request = {
      parent,
      documentInputConfig,
      targetLanguageCode,
    };

    const [response] = await client.translateDocument(request);

    console.log(`Detected source language: ${response.documentTranslation?.detectedLanguageCode}`);
    console.log(`Translated document size: ${response.documentTranslation?.byteStreamOutputs?.[0]?.length ?? 0} bytes`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check the request parameters and document format: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Check that the document is valid and supported: ${err.message}`
      );
    } else {
      console.error(
        `Error: TranslateDocument request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_translate_document]

module.exports = { translateDocument };