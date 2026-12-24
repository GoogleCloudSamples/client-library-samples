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

// [START documentai_v1_documentprocessorservice_processorversion_delete]

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Document AI processor version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Document AI location (for example, 'us' or 'eu').
 * @param {string} processorId - The server-generated ID of the processor.
 * @param {string} processorVersionId - The server-generated ID of the processor version to delete.
 */
async function deleteProcessorVersion(
  projectId,
  locationId,
  processorId,
  processorVersionId
) {
  const client = new DocumentProcessorServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  const name = client.processorVersionPath(
    projectId,
    locationId,
    processorId,
    processorVersionId
  );

  // Google-managed pretrained processor versions cannot be deleted
  if (processorVersionId.startsWith('pretrained-')) {
    console.log(
      `Processor version ${name} is pretrained by Google and cannot be deleted.`
    );
    return;
  }

  try {
    // DeleteProcessorVersion is a long-running operation
    const [operation] = await client.deleteProcessorVersion({name});
    await operation.promise();

    console.log(`Deleted processor version: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Ensure the resource is undeployed and not set as default before deletion: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the processor version is valid and not pretrained: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteProcessorVersion request failed for processor version ${processorVersionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END documentai_v1_documentprocessorservice_processorversion_delete]

module.exports = {deleteProcessorVersion};