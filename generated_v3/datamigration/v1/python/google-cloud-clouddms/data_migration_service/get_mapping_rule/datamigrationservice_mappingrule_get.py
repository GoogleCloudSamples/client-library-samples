# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START datamigration_v1_datamigrationservice_mappingrule_get]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def get_mapping_rule(
    project_id: str,
    location_id: str,
    conversion_workspace_id: str,
    mapping_rule_id: str,
) -> None:
    """Retrieves details of a mapping rule in a conversion workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Cloud region or location for the conversion workspace.
        conversion_workspace_id: The ID of the parent conversion workspace.
        mapping_rule_id: The ID of the mapping rule to retrieve. An optional
          revision ID can be suffixed (for example, 'rule_id@revision_id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/conversionWorkspaces/{conversion_workspace_id}/mappingRules/{mapping_rule_id}"
    )

    request = clouddms_v1.GetMappingRuleRequest(
        name=name,
    )

    try:
        response = client.get_mapping_rule(request=request)
        print(f"Retrieved mapping rule: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Rule order: {response.rule_order}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve mapping rule (project_id={project_id}, "
            f"location_id={location_id}, conversion_workspace_id={conversion_workspace_id}, "
            f"mapping_rule_id={mapping_rule_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END datamigration_v1_datamigrationservice_mappingrule_get]