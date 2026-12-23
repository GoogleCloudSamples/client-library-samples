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

// [START modelarmor_v1_modelarmor_sanitize_model_response]
'use strict';

const {ModelArmorClient} = require('@google-cloud/modelarmor');

/**
 * Sanitizes a model response using a Model Armor template.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The region or location identifier.
 * @param {string} templateId - The identifier of the Model Armor template.
 */
async function sanitizeModelResponse(projectId, locationId, templateId) {
  const client = new ModelArmorClient({
    apiEndpoint: `modelarmor.${locationId}.rep.googleapis.com`,
  });
  try {
    const name = `projects/${projectId}/locations/${locationId}/templates/${templateId}`;
    const modelResponseData = {
      text: 'Example model response text to inspect and sanitize.',
    };

    const request = {
      name,
      modelResponseData,
    };

    const [response] = await client.sanitizeModelResponse(request);

    console.log('Sanitization result:', JSON.stringify(response.sanitizationResult, null, 2));
  } catch (err) {
    console.error(
      `error: failed to sanitize model response (project=${projectId}, location=${locationId}, template=${templateId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { sanitizeModelResponse };
// [END modelarmor_v1_modelarmor_sanitize_model_response]