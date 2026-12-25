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

// [START documentai_v1beta3_documentprocessorservice_batch_process_documents]
'use strict';

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai').v1beta3;

/**
 * Batch processes documents in Cloud Storage using a Document AI processor.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the processor is located (for example, 'us' or 'eu').
 * @param {string} processorId - The server-generated ID of the processor (for example, 'example-processor-id').
 * @param {string} bucketName - The Cloud Storage bucket name for input and output documents (for example, 'example-bucket').
 */
async function batchProcessDocuments(projectId, locationId, processorId, bucketName) {
  const client = new DocumentProcessorServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/processors/${processorId}`;
    const inputDocuments = {
      gcsPrefix: {
        gcsUriPrefix: `gs://${bucketName}/input/`,
      },
    };
    const documentOutputConfig = {
      gcsOutputConfig: {
        gcsUri: `gs://${bucketName}/output/`,
      },
    };

    const request = {
      name,
      inputDocuments,
      documentOutputConfig,
    };

    const [operation] = await client.batchProcessDocuments(request);
    console.log(`Operation initiated: ${operation.name}`);

    // Wait for the long-running operation to complete
    await operation.promise();
    console.log(`Batch process operation completed: ${operation.name}`);
  } catch (err) {
    console.error(
      `error: batchProcessDocuments failed for project=${projectId} location=${locationId} processor=${processorId} bucket=${bucketName}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { batchProcessDocuments };
// [END documentai_v1beta3_documentprocessorservice_batch_process_documents]