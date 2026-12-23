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

// [START documentai_v1beta3_documentservice_documents_list]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/documentai').v1beta3;

/**
 * Lists documents in a Document AI processor dataset.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location of the processor (for example, 'us' or 'eu').
 * @param {string} processorId - The server-generated ID of the processor (for example, 'example-processor-id').
 */
async function listDocuments(projectId, locationId, processorId) {
  const client = new DocumentServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  try {
    const dataset = `projects/${projectId}/locations/${locationId}/processors/${processorId}/dataset`;

    const request = {
      dataset,
      pageSize: 10,
    };

    const [documents] = await client.listDocuments(request);

    console.log(`Listed ${documents.length} document(s).`);
    for (const doc of documents) {
      const documentIdentifier =
        doc.displayName ||
        doc.documentId?.gcsManagedDocId?.gcsUri ||
        doc.documentId?.unmanagedDocId?.docId ||
        'Unnamed document';
      console.log(`- Document: ${documentIdentifier}`);
    }
  } catch (err) {
    console.error(
      `error: listDocuments failed (projectId=${projectId}, locationId=${locationId}, processorId=${processorId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { listDocuments };
// [END documentai_v1beta3_documentservice_documents_list]