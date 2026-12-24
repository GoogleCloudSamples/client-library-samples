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

# [START bigtable_v2_bigtableinstanceadmin_appprofiles_list]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableInstanceAdminClient()


def list_app_profiles(project_id: str, instance_id: str) -> None:
    """Lists app profiles for a Cloud Bigtable instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The caller-assigned ID of the Bigtable instance.
    """
    parent = f"projects/{project_id}/instances/{instance_id}"

    try:
        page_result = client.list_app_profiles(parent=parent)
        for app_profile in page_result:
            print(f"App profile name: {app_profile.name}")
            print(f"Description: {app_profile.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: list_app_profiles failed for instance {instance_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigtable_v2_bigtableinstanceadmin_appprofiles_list]