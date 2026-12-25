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

// [START contactcenterinsights_v1_contactcenterinsights_view_delete]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Deletes a Contact Center Insights view.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} viewId - The server-generated or existing identifier of the view to delete.
 */
async function deleteView(projectId, locationId, viewId) {
  try {
    const name = client.viewPath(projectId, locationId, viewId);

    const request = {
      name,
    };

    await client.deleteView(request);
    console.log(`Deleted view: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteView request failed for view ${viewId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_view_delete]

module.exports = { deleteView };