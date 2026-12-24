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

// [START managedkafka_v1_managedkafka_add_acl_entry]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');

const client = new ManagedKafkaClient();

/**
 * Adds an ACL entry to a Managed Service for Apache Kafka ACL.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the Kafka cluster hosting the ACL.
 * @param {string} aclId - The ID representing the ACL resource pattern (for example, 'cluster', 'topic/example-topic', or 'allTopics').
 */
async function addAclEntry(projectId, locationId, clusterId, aclId) {
  try {
    const acl = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/acls/${aclId}`;
    const aclEntry = {
      principal: 'User:example-sa@example-project-id.iam.gserviceaccount.com',
      permissionType: 'ALLOW',
      operation: 'DESCRIBE',
      host: '*',
    };

    const [response] = await client.addAclEntry({
      acl,
      aclEntry,
    });

    console.log(`ACL Name: ${response.acl.name}`);
    console.log(`ACL Created: ${response.aclCreated}`);
    console.log(`Pattern Type: ${response.acl.patternType}`);
    console.log(`Resource Type: ${response.acl.resourceType}`);
  } catch (err) {
    console.error(
      `error: Failed to add ACL entry for project=${projectId}, location=${locationId}, cluster=${clusterId}, acl=${aclId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { addAclEntry };
// [END managedkafka_v1_managedkafka_add_acl_entry]