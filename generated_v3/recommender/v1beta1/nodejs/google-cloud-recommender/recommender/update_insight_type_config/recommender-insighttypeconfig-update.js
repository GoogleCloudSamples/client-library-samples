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

// [START recommender_v1beta1_recommender_insighttypeconfig_update]

const {RecommenderClient} = require('@google-cloud/recommender');
const {status} = require('@grpc/grpc-js');

const client = new RecommenderClient();

/**
 * Updates the configuration for a Recommender insight type.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} insightTypeId - The insight type identifier (for example, 'google.compute.firewall.Insight').
 */
async function updateInsightTypeConfig(projectId, locationId, insightTypeId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/insightTypes/${insightTypeId}/config`;

    // Retrieve the existing configuration to obtain the current etag for optimistic locking
    const [currentConfig] = await client.getInsightTypeConfig({name});

    const insightTypeConfig = {
      name,
      displayName: 'Updated Demo Title',
      etag: currentConfig.etag,
    };

    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateInsightTypeConfig({
      insightTypeConfig,
      updateMask,
    });

    console.log(`Updated insight type config: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the insight type config exists and the resource identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the resource state and etag are valid before retrying: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateInsightTypeConfig failed for insight type ${insightTypeId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END recommender_v1beta1_recommender_insighttypeconfig_update]

module.exports = { updateInsightTypeConfig };