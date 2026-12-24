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

// [START retail_v2_generativequestionservice_generativequestionconfigs_list]

const {GenerativeQuestionServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeQuestionServiceClient();

/**
 * Use the listGenerativeQuestionConfigs method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} catalogId - The Retail catalog ID (for example, 'default_catalog').
 */
async function listGenerativeQuestionConfigs(projectId, locationId, catalogId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const [response] = await client.listGenerativeQuestionConfigs({
      parent,
    });

    console.log('Generative question configurations:');
    for (const config of response.generativeQuestionConfigs || []) {
      console.log(`- Facet: ${config.facet}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: listGenerativeQuestionConfigs failed for catalog ${catalogId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_generativequestionservice_generativequestionconfigs_list]

module.exports = { listGenerativeQuestionConfigs };