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

// [START cloudresourcemanager_v3_tagvalues_namespacedtagvalue_get]

const {TagValuesClient} = require('@google-cloud/resource-manager');
const {status} = require('@grpc/grpc-js');

const client = new TagValuesClient();

/**
 * Retrieves a TagValue by its namespaced name.
 *
 * @param {string} projectId - The Google Cloud project ID that owns the parent TagKey.
 * @param {string} tagKeyShortId - The user-assigned short name of the parent TagKey.
 * @param {string} tagValueShortId - The user-assigned short name of the TagValue to retrieve.
 */
async function getNamespacedTagValue(projectId, tagKeyShortId, tagValueShortId) {
  try {
    // Format the namespaced TagValue name as '<project_id>/<tag_key_short_id>/<tag_value_short_id>'
    const name = `${projectId}/${tagKeyShortId}/${tagValueShortId}`;

    const [tagValue] = await client.getNamespacedTagValue({name});

    console.log(`Retrieved TagValue: ${tagValue.name}`);
    console.log(`Namespaced name: ${tagValue.namespacedName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetNamespacedTagValue request failed for TagValue ${tagValueShortId} under TagKey ${tagKeyShortId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudresourcemanager_v3_tagvalues_namespacedtagvalue_get]

module.exports = { getNamespacedTagValue };