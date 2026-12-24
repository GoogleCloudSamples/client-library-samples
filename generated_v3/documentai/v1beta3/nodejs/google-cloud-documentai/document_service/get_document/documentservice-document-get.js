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

// [START documentai_v1beta3_documentservice_document_get]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/documentai').v1beta3;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a document from a Document AI processor dataset.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us')
 * @param {string} processorId - ID of the Processor (for example, 'example-processor-id')
 * @param {string} documentId - ID of the Document (for example, 'example-document-id')
 */
async function getDocument(projectId, locationId, processorId, documentId) {
  const client = new DocumentServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  try {
    const dataset = `projects/${projectId}/locations/${locationId}/processors/${processorId}/dataset`;

    const request = {
      dataset,
      documentId: {
        unmanagedDocId: {
          docId: documentId,
        },
      },
    };

    const [response] = await client.getDocument(request);

    console.log(`Dataset: ${dataset}`);
    console.log(`Document ID: ${documentId}`);
    if (response.document) {
      console.log(`Document MIME type: ${response.document.mimeType}`);
      console.log(`Document pages: ${response.document.pages ? response.document.pages.length : 0}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: document ${documentId} not found in project ${projectId} location ${locationId} processor ${processorId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for document ${documentId} in project ${projectId} location ${locationId} processor ${processorId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for document ${documentId} in project ${projectId} location ${locationId} processor ${processorId}: ${err.message}`);
    } else {
      console.error(`error: failed to retrieve document ${documentId} in project ${projectId} location ${locationId} processor ${processorId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getDocument };
// [END documentai_v1beta3_documentservice_document_get]