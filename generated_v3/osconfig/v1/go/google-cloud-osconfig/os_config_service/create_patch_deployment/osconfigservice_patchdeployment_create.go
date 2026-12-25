// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START osconfig_v1_osconfigservice_patchdeployment_create]

import (
	"context"
	"fmt"
	"io"

	osconfig "cloud.google.com/go/osconfig/apiv1"
	osconfigpb "cloud.google.com/go/osconfig/apiv1/osconfigpb"
	"google.golang.org/genproto/googleapis/type/datetime"
	"google.golang.org/genproto/googleapis/type/dayofweek"
	"google.golang.org/genproto/googleapis/type/timeofday"
)

// createPatchDeployment creates a patch deployment scheduled to run weekly across all VM instances in a project.
func createPatchDeployment(ctx context.Context, w io.Writer, projectID string, patchDeploymentID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)

	recurringSchedule := &osconfigpb.RecurringSchedule{
		TimeZone: &datetime.TimeZone{
			Id: "UTC",
		},
		TimeOfDay: &timeofday.TimeOfDay{
			Hours:   0,
			Minutes: 0,
			Seconds: 0,
			Nanos:   0,
		},
		Frequency: osconfigpb.RecurringSchedule_WEEKLY,
		ScheduleConfig: &osconfigpb.RecurringSchedule_Weekly{
			Weekly: &osconfigpb.WeeklySchedule{
				DayOfWeek: dayofweek.DayOfWeek_SUNDAY,
			},
		},
	}

	patchDeployment := &osconfigpb.PatchDeployment{
		InstanceFilter: &osconfigpb.PatchInstanceFilter{
			All: true,
		},
		Schedule: &osconfigpb.PatchDeployment_RecurringSchedule{
			RecurringSchedule: recurringSchedule,
		},
	}

	client, err := osconfig.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating osconfig client: %w", err)
	}
	defer client.Close()

	req := &osconfigpb.CreatePatchDeploymentRequest{
		Parent:            parent,
		PatchDeploymentId: patchDeploymentID,
		PatchDeployment:   patchDeployment,
	}

	resp, err := client.CreatePatchDeployment(ctx, req)
	if err != nil {
		return fmt.Errorf("creating patch deployment %q in project %q: %w", patchDeploymentID, projectID, err)
	}

	fmt.Fprintf(w, "Created patch deployment: %s\n", resp.GetName())
	return nil
}

// [END osconfig_v1_osconfigservice_patchdeployment_create]