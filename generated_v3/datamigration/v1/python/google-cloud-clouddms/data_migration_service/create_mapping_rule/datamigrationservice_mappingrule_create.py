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

# [START datamigration_v1_datamigrationservice_mappingrule_create]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1


def create_mapping_rule(
    mapping_rule_id: str,
    project_id: str,
    location_id: str,
    conversion_workspace_id: str,
) -> None:
    """Creates a mapping rule in a conversion workspace.

    Args:
        mapping_rule_id: The client-assigned ID for the new mapping rule (for example, 'example-mapping-rule').
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        conversion_workspace_id: The ID of the parent conversion workspace.
    """
    client = clouddms_v1.DataMigrationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/conversionWorkspaces/{conversion_workspace_id}"
    mapping_rule = clouddms_v1.MappingRule(
        display_name="example-mapping-rule",
        state=clouddms_v1.MappingRule.State.ENABLED,
        rule_scope=clouddms_v1.DatabaseEntityType.DATABASE_ENTITY_TYPE_TABLE,
        rule_order=1,
        filter=clouddms_v1.MappingRuleFilter(entities=["src_table"]),
        single_entity_rename=clouddms_v1.SingleEntityRename(new_name="dest_table"),
    )

    try:
        response = client.create_mapping_rule(
            parent=parent,
            mapping_rule_id=mapping_rule_id,
            mapping_rule=mapping_rule,
        )
        print(f"Created mapping rule: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Choose a unique mapping rule ID or verify if the resource already exists: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent conversion workspace exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateMappingRule request failed for mapping rule {mapping_rule_id} in workspace {conversion_workspace_id} for project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datamigration_v1_datamigrationservice_mappingrule_create]