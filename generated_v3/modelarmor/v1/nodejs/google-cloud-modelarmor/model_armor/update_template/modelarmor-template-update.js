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

// [START modelarmor_v1_modelarmor_template_update]
'use strict';

const {ModelArmorClient} = require('@google-cloud/modelarmor');

/**
 * Updates a Model Armor template's labels.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region ID.
 * @param {string} templateId - The Model Armor template ID.
 */
async function updateTemplate(projectId, locationId, templateId) {
  const client = new ModelArmorClient({
    apiEndpoint: `modelarmor.${locationId}.rep.googleapis.com`,
  });

  try {
    // Construct the resource name and the updated template fields
    const template = {
      name: `projects/${projectId}/locations/${locationId}/templates/${templateId}`,
      labels: {
        env: 'prod',
      },
    };

    // Specify the field mask to perform a single-path update
    const updateMask = {
      paths: ['labels'],
    };

    const request = {
      template,
      updateMask,
    };

    const [response] = await client.updateTemplate(request);
    console.log(`Updated template: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels || {})}`);
  } catch (err) {
    console.error(
      `error: Failed to update template ${templateId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateTemplate };
// [END modelarmor_v1_modelarmor_template_update]