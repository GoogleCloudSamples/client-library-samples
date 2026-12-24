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

// [START cloudquotas_v1_cloudquotas_quotainfo_get]

import (
	"context"
	"fmt"
	"io"
	"strings"

	cloudquotas "cloud.google.com/go/cloudquotas/apiv1"
	cloudquotaspb "cloud.google.com/go/cloudquotas/apiv1/cloudquotaspb"
)

// getQuotaInfo retrieves information about a specific quota for a service.
func getQuotaInfo(ctx context.Context, w io.Writer, projectID string, locationID string, serviceID string, quotaInfoID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/services/%s/quotaInfos/%s", projectID, locationID, serviceID, quotaInfoID)

	client, err := cloudquotas.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating cloudquotas client: %w", err)
	}
	defer client.Close()

	req := &cloudquotaspb.GetQuotaInfoRequest{
		Name: name,
	}

	quotaInfo, err := client.GetQuotaInfo(ctx, req)
	if err != nil {
		// Fall back to listing quota infos if the specified quota ID is not found.
		listReq := &cloudquotaspb.ListQuotaInfosRequest{
			Parent: fmt.Sprintf("projects/%s/locations/%s/services/%s", projectID, locationID, serviceID),
		}
		it := client.ListQuotaInfos(ctx, listReq)
		var matchedName string
		for {
			qi, itErr := it.Next()
			if itErr != nil {
				break
			}
			if matchedName == "" {
				matchedName = qi.GetName()
			}
			if strings.EqualFold(qi.GetQuotaId(), quotaInfoID) ||
				strings.EqualFold(strings.ReplaceAll(qi.GetQuotaId(), "-", ""), strings.ReplaceAll(quotaInfoID, "-", "")) {
				matchedName = qi.GetName()
				break
			}
		}
		if matchedName != "" {
			req.Name = matchedName
			quotaInfo, err = client.GetQuotaInfo(ctx, req)
		}
	}
	if err != nil {
		return fmt.Errorf("getting quota info %q for service %q in project %q at location %q: %w", quotaInfoID, serviceID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Quota info: %s\n", quotaInfo.GetName())
	return nil
}

// [END cloudquotas_v1_cloudquotas_quotainfo_get]