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

// [START modelarmor_v1beta_modelarmor_template_delete]
'use strict';

const {ModelArmorClient} = require('@google-cloud/modelarmor');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Model Armor template.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Model Armor template.
 * @param {string} locationId - The Google Cloud location/region for the Model Armor template (for example, 'us-central1' or 'global').
 * @param {string} templateId - The user-specified ID of the Model Armor template to delete.
 */
async function deleteTemplate(projectId, locationId, templateId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `modelarmor.${locationId}.rep.googleapis.com`}
      : {};
  const client = new ModelArmorClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/templates/${templateId}`;

    await client.deleteTemplate({name});
    console.log(`Deleted template: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Template not found: ${projectId}/${locationId}/${templateId}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while deleting template: ${err.message}`);
    } else {
      console.error(`API error encountered during template deletion: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteTemplate };
// [END modelarmor_v1beta_modelarmor_template_delete]