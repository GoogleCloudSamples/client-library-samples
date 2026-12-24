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

// [START modelarmor_v1beta_modelarmor_templates_list]
'use strict';

const {ModelArmorClient} = require('@google-cloud/modelarmor');

/**
 * Lists Model Armor templates in a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 */
async function listTemplates(projectId, locationId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `modelarmor.${locationId}.rep.googleapis.com`}
      : {};
  const client = new ModelArmorClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [templates] = await client.listTemplates(request);

    if (!templates || templates.length === 0) {
      console.log(`No templates found in ${parent}.`);
      return;
    }

    for (const template of templates) {
      console.log(`Template name: ${template.name}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list templates for project=${projectId} location=${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listTemplates };
// [END modelarmor_v1beta_modelarmor_templates_list]