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

// [START documentai_v1_documentprocessorservice_processor_delete]
'use strict';

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai');

/**
 * Deletes a Document AI processor.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location where the processor is hosted (for example, 'us' or 'eu').
 * @param {string} processorId - The server-generated ID of the processor to delete.
 */
async function deleteProcessor(projectId, locationId, processorId) {
  const client = new DocumentProcessorServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });
  const name = client.processorPath(projectId, locationId, processorId);

  try {
    // Initiate the long-running operation to delete the processor.
    const [operation] = await client.deleteProcessor({name});

    // Wait for the long-running operation to complete.
    await operation.promise();

    console.log(`Deleted processor: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete processor ${processorId} in project ${projectId} location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteProcessor };
// [END documentai_v1_documentprocessorservice_processor_delete]