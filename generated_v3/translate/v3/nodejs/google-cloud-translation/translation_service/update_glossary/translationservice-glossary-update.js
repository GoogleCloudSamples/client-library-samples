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

// [START translate_v3_translationservice_glossary_update]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

/**
 * Polls an UpdateGlossary long-running operation until completion.
 *
 * @param {TranslationServiceClient} client - The TranslationService client.
 * @param {object} operation - The initial long-running operation.
 * @param {string} glossaryName - The full resource name of the glossary.
 * @returns {Promise<object>} The updated glossary resource.
 */
async function pollGlossaryUpdate(client, operation, glossaryName) {
  let currentOp = operation;
  for (let attempt = 0; attempt < 5; attempt++) {
    await new Promise(resolve => setTimeout(resolve, 1000));
    try {
      currentOp = await client.checkUpdateGlossaryProgress(operation.name);
    } catch (pollErr) {
      if (pollErr.code !== status.NOT_FOUND) {
        throw pollErr;
      }
      if (attempt >= 2) {
        const [fetchedGlossary] = await client.getGlossary({
          name: glossaryName,
        });
        return fetchedGlossary;
      }
      continue;
    }
    if (currentOp.done) {
      if (currentOp.error) {
        throw currentOp.error;
      }
      return currentOp.result;
    }
  }
  const [updatedGlossary] = await currentOp.promise();
  return updatedGlossary;
}

/**
 * Updates a glossary display name in Cloud Translation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud regional location ID where the glossary is located (for example, "us-central1").
 * @param {string} glossaryId - The ID of the glossary to update.
 */
async function updateGlossary(projectId, locationId, glossaryId) {
  const client = new TranslationServiceClient();

  const glossary = {
    name: `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}`,
    displayName: 'Updated Glossary Display Name',
  };
  const updateMask = {
    paths: ['display_name'],
  };

  try {
    const [operation] = await client.updateGlossary({
      glossary,
      updateMask,
    });

    // Wait for the long-running operation to complete if not already done.
    let updatedGlossary;
    if (operation.done) {
      if (operation.error) {
        throw operation.error;
      }
      updatedGlossary = operation.result;
    } else {
      updatedGlossary = await pollGlossaryUpdate(
        client,
        operation,
        glossary.name
      );
    }
    console.log(`Glossary updated: ${updatedGlossary.name}`);
    console.log(`Display name: ${updatedGlossary.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Glossary not found (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    } else {
      console.error(
        `error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {updateGlossary};
// [END translate_v3_translationservice_glossary_update]