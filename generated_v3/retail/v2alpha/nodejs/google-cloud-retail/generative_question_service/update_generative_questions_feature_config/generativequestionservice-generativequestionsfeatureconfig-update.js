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

// [START retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_update]

const {GenerativeQuestionServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeQuestionServiceClient();

/**
 * Use the updateGenerativeQuestionsFeatureConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID for the catalog, typically 'global'.
 * @param {string} catalogId - The ID of the Retail catalog, typically 'default_catalog'.
 */
async function updateGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId) {
  try {
    const generativeQuestionsFeatureConfig = {
      catalog: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`,
      minimumProducts: 5,
    };
    const updateMask = {
      paths: ['minimum_products'],
    };

    const request = {
      generativeQuestionsFeatureConfig,
      updateMask,
    };

    const [response] = await client.updateGenerativeQuestionsFeatureConfig(request);

    console.log(`Updated generative questions feature config for catalog: ${response.catalog}`);
    console.log(`Minimum products required: ${response.minimumProducts}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateGenerativeQuestionsFeatureConfig failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_update]

module.exports = { updateGenerativeQuestionsFeatureConfig };