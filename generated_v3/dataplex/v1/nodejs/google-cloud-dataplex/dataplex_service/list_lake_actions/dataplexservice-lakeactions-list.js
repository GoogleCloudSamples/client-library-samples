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

// [START dataplex_v1_dataplexservice_lakeactions_list]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');

const client = new DataplexServiceClient();

/**
 * Lists actions for a Dataplex lake.
 *
 * @param {string} locationId - The Google Cloud region where the lake is located (for example, 'us-central1').
 * @param {string} lakeId - The ID of the Dataplex lake (for example, 'example-lake').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listLakeActions(locationId, lakeId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}`;

    const [actions] = await client.listLakeActions({
      parent,
    });

    if (!actions || actions.length === 0) {
      console.log(`No actions found for lake: ${parent}`);
      return;
    }

    for (const action of actions) {
      console.log(`Action name: ${action.name}`);
      console.log(`Action category: ${action.category}`);
      console.log(`Action issue: ${action.issue}`);
      console.log(`Action detect time: ${JSON.stringify(action.detectTime)}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list lake actions for project=${projectId}, location=${locationId}, lake=${lakeId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listLakeActions };
// [END dataplex_v1_dataplexservice_lakeactions_list]