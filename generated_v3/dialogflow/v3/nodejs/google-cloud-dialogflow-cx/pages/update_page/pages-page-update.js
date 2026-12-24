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

// [START dialogflow_v3_pages_page_update]
'use strict';

const {PagesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new PagesClient();

/**
 * Updates a Dialogflow CX page display name.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID (for example, 'global' or 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} flowId - The ID of the flow containing the page.
 * @param {string} pageId - The ID of the page to update.
 */
async function updatePage(projectId, locationId, agentId, flowId, pageId) {
  try {
    // Configure regional endpoint when location is not global.
    const pagesClient =
      locationId && locationId !== 'global'
        ? new PagesClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          })
        : client;

    const page = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/pages/${pageId}`,
      displayName: 'example-updated-page',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await pagesClient.updatePage({
      page,
      updateMask,
    });

    console.log(`Updated page: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Page not found (project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}, page=${pageId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}, page=${pageId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}, page=${pageId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google Cloud API error (code ${err.code}, project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}, page=${pageId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updatePage };
// [END dialogflow_v3_pages_page_update]