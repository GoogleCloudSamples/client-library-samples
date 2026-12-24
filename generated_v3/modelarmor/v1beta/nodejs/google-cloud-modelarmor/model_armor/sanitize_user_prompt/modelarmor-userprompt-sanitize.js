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

// [START modelarmor_v1beta_modelarmor_sanitize_user_prompt]
'use strict';

const {ModelArmorClient} = require('@google-cloud/modelarmor');
const {status} = require('@grpc/grpc-js');

/**
 * Sanitizes a user prompt using a Model Armor template.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the template.
 * @param {string} templateId - The ID of the Model Armor template.
 */
async function sanitizeUserPrompt(projectId, locationId, templateId) {
  const client = new ModelArmorClient({
    apiEndpoint: `modelarmor.${locationId}.rep.googleapis.com`,
  });

  try {
    const userPromptData = {
      text: 'Write a python function to add two numbers.',
    };
    const name = `projects/${projectId}/locations/${locationId}/templates/${templateId}`;

    const request = {
      name,
      userPromptData,
    };

    const [response] = await client.sanitizeUserPrompt(request);
    console.log(`Sanitization match state: ${response.sanitizationResult?.filterMatchState}`);
    console.log(`Sanitization details: ${JSON.stringify(response.sanitizationResult)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Template not found (project=${projectId}, location=${locationId}, template=${templateId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, template=${templateId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, template=${templateId}): ${err.message}`);
    } else {
      console.error(`error: Google Cloud API error (project=${projectId}, location=${locationId}, template=${templateId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { sanitizeUserPrompt };
// [END modelarmor_v1beta_modelarmor_sanitize_user_prompt]