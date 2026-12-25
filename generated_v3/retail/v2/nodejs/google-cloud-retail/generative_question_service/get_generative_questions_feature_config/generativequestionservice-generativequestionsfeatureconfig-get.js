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

// [START retail_v2_generativequestionservice_generativequestionsfeatureconfig_get]

const {GenerativeQuestionServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeQuestionServiceClient();

/**
 * Use the getGenerativeQuestionsFeatureConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the catalog is located, typically 'global'.
 * @param {string} catalogId - The ID of the Retail catalog, typically 'default_catalog'.
 */
async function getGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId) {
  const catalog = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

  const request = {
    catalog,
  };

  try {
    const [response] = await client.getGenerativeQuestionsFeatureConfig(request);
    console.log(`Retrieved generative questions feature configuration for: ${response.catalog}`);
    console.log(`Feature enabled: ${response.featureEnabled}`);
    console.log(`Minimum products: ${response.minimumProducts}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetGenerativeQuestionsFeatureConfig request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_generativequestionservice_generativequestionsfeatureconfig_get]

module.exports = { getGenerativeQuestionsFeatureConfig };