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

// [START datamigration_v1_datamigrationservice_mappingrule_get]
'use strict';

const {DataMigrationServiceClient} = require('@google-cloud/dms');

const client = new DataMigrationServiceClient();

/**
 * Retrieves details of a mapping rule in a conversion workspace.
 *
 * @param {string} projectId - The ID of the Google Cloud project containing the conversion workspace.
 * @param {string} locationId - The Google Cloud region where the conversion workspace is located.
 * @param {string} conversionWorkspaceId - The ID of the conversion workspace that owns the mapping rule.
 * @param {string} mappingRuleId - The ID of the mapping rule to retrieve, optionally suffixed with a revision ID.
 */
async function getMappingRule(projectId, locationId, conversionWorkspaceId, mappingRuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/conversionWorkspaces/${conversionWorkspaceId}/mappingRules/${mappingRuleId}`;

    const request = {
      name,
    };

    const [mappingRule] = await client.getMappingRule(request);

    console.log(`Retrieved mapping rule: ${mappingRule.name}`);
    console.log(`Display name: ${mappingRule.displayName}`);
    console.log(`Rule order: ${mappingRule.ruleOrder}`);
    console.log(`State: ${mappingRule.state}`);
  } catch (err) {
    console.error(
      `error: Failed to retrieve mapping rule (projectId=${projectId}, locationId=${locationId}, conversionWorkspaceId=${conversionWorkspaceId}, mappingRuleId=${mappingRuleId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getMappingRule };
// [END datamigration_v1_datamigrationservice_mappingrule_get]