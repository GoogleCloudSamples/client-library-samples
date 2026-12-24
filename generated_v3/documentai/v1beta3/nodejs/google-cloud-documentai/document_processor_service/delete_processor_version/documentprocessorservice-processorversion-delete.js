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

// [START documentai_v1beta3_documentprocessorservice_processorversion_delete]
'use strict';

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai');

/**
 * Deletes a processor version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the processor (for example, 'us' or 'eu').
 * @param {string} processorId - The server-generated ID of the processor.
 * @param {string} processorVersionId - The server-generated ID of the processor version to delete.
 */
async function deleteProcessorVersion(projectId, locationId, processorId, processorVersionId) {
  const client = new DocumentProcessorServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  try {
    const name = client.processorVersionPath(
      projectId,
      locationId,
      processorId,
      processorVersionId
    );

    const [operation] = await client.deleteProcessorVersion({name});
    console.log(`Operation initiated: ${operation.name}`);

    await operation.promise();
    console.log(`Successfully deleted processor version: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete processor version (projectId=${projectId}, locationId=${locationId}, processorId=${processorId}, processorVersionId=${processorVersionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteProcessorVersion };
// [END documentai_v1beta3_documentprocessorservice_processorversion_delete]